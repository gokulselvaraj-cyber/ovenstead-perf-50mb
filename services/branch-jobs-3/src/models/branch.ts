export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Branch {
  id: string;
  accountId: string;
  updatedAt: string;
  externalId?: string;
  ratePercent: number;
  active: boolean;
  amount?: number;
  createdAt: string;
  score: number;
  dueDate?: string;
  attempts: number;
  currency: string;
  status?: string;
  productCode: string;
  region: string;
  reasonCode?: string;
  customerId: string;
  limitAmount: number;
  reference?: string;
  term: number;
  expiryDate: string;
  priority?: number;
  feeAmount: number;
  channel: string;
  branchCode?: string;
  approvedBy: string;
  note: string;
  effectiveDate?: string;
  riskBand: string;
}
