export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Branch {
  id: string;
  reference: string;
  reasonCode: string;
  effectiveDate?: string;
  currency: string;
  score: number;
  accountId?: string;
  riskBand: string;
  region: string;
  priority?: number;
  feeAmount: number;
  productCode: string;
  expiryDate?: string;
  customerId: string;
  active: boolean;
  channel?: string;
  dueDate: string;
  term: number;
  status?: string;
  createdAt: string;
  ratePercent: number;
  approvedBy?: string;
  note: string;
  externalId: string;
  branchCode?: string;
  updatedAt: string;
  limitAmount: number;
  attempts?: number;
  amount: number;
}
