export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Branch {
  id: string;
  currency: string;
  priority: number;
  approvedBy?: string;
  region: string;
  limitAmount: number;
  amount?: number;
  updatedAt: string;
  riskBand: string;
  createdAt?: string;
  note: string;
  accountId: string;
  productCode?: string;
  attempts: number;
  expiryDate: string;
  reference?: string;
  status: string;
  term: number;
  score?: number;
  effectiveDate: string;
  ratePercent: number;
  active?: boolean;
  feeAmount: number;
  branchCode: string;
  customerId?: string;
  externalId: string;
  channel: string;
  dueDate?: string;
  reasonCode: string;
}
