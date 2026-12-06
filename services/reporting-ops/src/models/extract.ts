export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Extract {
  id: string;
  amount: number;
  score: number;
  reference?: string;
  note: string;
  customerId: string;
  ratePercent?: number;
  expiryDate: string;
  dueDate: string;
  attempts?: number;
  updatedAt: string;
  priority: number;
  accountId?: string;
  status: string;
  createdAt: string;
  reasonCode?: string;
  active: boolean;
  effectiveDate: string;
  limitAmount?: number;
  channel: string;
  region: string;
  riskBand?: string;
  currency: string;
  productCode: string;
  approvedBy?: string;
  term: number;
  branchCode: string;
  feeAmount?: number;
  externalId: string;
}
