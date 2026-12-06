export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface CardLimit {
  id: string;
  accountId: string;
  productCode: string;
  reference?: string;
  ratePercent: number;
  score: number;
  status?: string;
  expiryDate: string;
  limitAmount: number;
  approvedBy?: string;
  effectiveDate: string;
  attempts: number;
  term?: number;
  currency: string;
  updatedAt: string;
  branchCode?: string;
  region: string;
  customerId: string;
  feeAmount?: number;
  reasonCode: string;
  priority: number;
  channel?: string;
  createdAt: string;
  dueDate: string;
  amount?: number;
  active: boolean;
  riskBand: string;
  externalId?: string;
  note: string;
}
