export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Resolution {
  id: string;
  currency: string;
  customerId: string;
  score?: number;
  ratePercent: number;
  reasonCode: string;
  createdAt?: string;
  note: string;
  priority: number;
  term?: number;
  effectiveDate: string;
  accountId: string;
  riskBand?: string;
  updatedAt: string;
  channel: string;
  dueDate?: string;
  region: string;
  externalId: string;
  limitAmount?: number;
  expiryDate: string;
  feeAmount: number;
  attempts?: number;
  active: boolean;
  productCode: string;
  amount?: number;
  branchCode: string;
  approvedBy: string;
  reference?: string;
  status: string;
}
